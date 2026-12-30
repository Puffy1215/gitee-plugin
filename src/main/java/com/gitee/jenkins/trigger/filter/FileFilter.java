package com.gitee.jenkins.trigger.filter;

public interface FileFilter {
    boolean isFileAllowed(String filename);
}
