package com.gitee.jenkins.trigger.filter;

public class AllFilesFilter implements FileFilter {

    @Override
    public boolean isFileAllowed(String filename) {
        return true;
    }
    
}
