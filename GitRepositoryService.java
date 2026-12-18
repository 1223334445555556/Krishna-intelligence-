package com.krishi.intelligence.service;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.Status;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.storage.file.FileRepositoryBuilder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Set;

/**
 * Small JGit utility for local repository operations. Callers should supply only
 * directories they own and should never expose arbitrary filesystem paths to users.
 */
@Service
public class GitRepositoryService {

    public void initialize(Path projectDirectory) throws IOException {
        try (Git ignored = Git.init().setDirectory(projectDirectory.toFile()).call()) {
            // Repository initialized in the selected project directory.
        } catch (org.eclipse.jgit.api.errors.GitAPIException e) {
            throw new IOException("Unable to initialize Git repository", e);
        }
    }

    public Set<String> changedFiles(Path projectDirectory) throws IOException {
        try (Repository repository = new FileRepositoryBuilder()
                .setGitDir(projectDirectory.resolve(".git").toFile())
                .readEnvironment().findGitDir().build();
             Git git = new Git(repository)) {
            Status status = git.status().call();
            java.util.HashSet<String> files = new java.util.HashSet<>();
            files.addAll(status.getAdded());
            files.addAll(status.getChanged());
            files.addAll(status.getModified());
            files.addAll(status.getUntracked());
            files.addAll(status.getRemoved());
            return Set.copyOf(files);
        } catch (org.eclipse.jgit.api.errors.GitAPIException e) {
            throw new IOException("Unable to read Git status", e);
        }
    }
}
