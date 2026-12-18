$(function () {
  const $modal = $('#modalBackdrop');
  let financeChart;

  function money(value) {
    return new Intl.NumberFormat('en-IN', { maximumFractionDigits: 0 }).format(Number(value || 0));
  }
  function showError(message) { $('#formError').text(message); }
  function openModal() { showError(''); $('#farmForm')[0].reset(); $modal.addClass('show'); }
  function closeModal() { $modal.removeClass('show'); }

  $('#openModal').on('click', openModal);
  $('#closeModal, #cancelModal').on('click', closeModal);
  $modal.on('click', function (event) { if (event.target === this) closeModal(); });

  function refreshDashboard() {
    $.getJSON('/api/farms/summary').done(function (s) {
      $('#totalFarms').text(s.totalFarms);
      $('#totalAcres').text(Number(s.totalAcres).toLocaleString('en-IN'));
      $('#totalRevenue').text(money(s.estimatedRevenue));
      $('#totalProfit').text(money(s.estimatedProfit));
    });
    $.getJSON('/api/farms').done(function (records) {
      const $body = $('#recordsBody').empty();
      if (!records.length) {
        $body.append('<tr class="empty-row"><td colspan="6">No records yet. Add your first farm record to get started.</td></tr>');
      }
      records.slice(-8).reverse().forEach(function (r) {
        const profit = Number(r.estimatedRevenue || 0) - Number(r.estimatedCost || 0);
        const initial = $('<span>').text((r.farmerName || 'F').charAt(0)).html();
        const row = $('<tr>');
        row.append($('<td class="farmer-cell">').append($('<span class="farmer-avatar">').text(initial)).append(document.createTextNode(r.farmerName)));
        row.append($('<td>').text(r.village));
        row.append($('<td>').append($('<span class="crop-tag">').text(r.crop)));
        row.append($('<td>').text(r.landAcres + ' ac'));
        row.append($('<td class="profit-cell">').text('₹' + money(profit)));
        row.append($('<td>').append($('<button class="delete-btn" title="Delete record">×</button>').attr('data-id', r.id)));
        $body.append(row);
      });
      renderChart(records);
    });
  }

  function renderChart(records) {
    const cost = records.reduce((sum, r) => sum + Number(r.estimatedCost || 0), 0);
    const revenue = records.reduce((sum, r) => sum + Number(r.estimatedRevenue || 0), 0);
    const ctx = document.getElementById('financeChart');
    if (!ctx || !window.Chart) return;
    if (financeChart) financeChart.destroy();
    financeChart = new Chart(ctx, {
      type: 'bar',
      data: { labels: ['All registered farms'], datasets: [
        { label: 'Estimated cost', data: [cost], backgroundColor: '#d9b36a', borderRadius: 5, barThickness: 24 },
        { label: 'Estimated revenue', data: [revenue], backgroundColor: '#4f946b', borderRadius: 5, barThickness: 24 }
      ]},
      options: { responsive: true, maintainAspectRatio: false, plugins: { legend: { display: false }, tooltip: { callbacks: { label: c => c.dataset.label + ': ₹' + money(c.raw) } } },
        scales: { x: { grid: { display: false }, ticks: { color: '#879187', font: { size: 10 } } },
          y: { beginAtZero: true, grid: { color: '#edf0ec' }, ticks: { color: '#879187', font: { size: 9 }, callback: v => '₹' + money(v) } } } }
    });
  }

  $('#farmForm').on('submit', function (event) {
    event.preventDefault();
    const data = Object.fromEntries(new FormData(this).entries());
    ['landAcres', 'estimatedCost', 'estimatedRevenue'].forEach(k => data[k] = data[k] === '' ? null : Number(data[k]));
    if (!data.estimatedCost) data.estimatedCost = 0;
    if (!data.estimatedRevenue) data.estimatedRevenue = 0;
    $.ajax({ url: '/api/farms', method: 'POST', contentType: 'application/json', data: JSON.stringify(data) })
      .done(function () { closeModal(); refreshDashboard(); })
      .fail(function (xhr) { showError(xhr.responseJSON?.message || 'Could not save record. Check the fields and try again.'); });
  });

  $('#recordsBody').on('click', '.delete-btn', function () {
    const id = $(this).data('id');
    if (!confirm('Delete this farm record?')) return;
    $.ajax({ url: '/api/farms/' + id, method: 'DELETE' })
      .done(refreshDashboard)
      .fail(() => alert('Could not delete this record.'));
  });

  refreshDashboard();
});
