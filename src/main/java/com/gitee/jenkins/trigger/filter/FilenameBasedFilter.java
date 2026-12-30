package com.gitee.jenkins.trigger.filter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.util.AntPathMatcher;

import com.google.common.base.Splitter;

public class FilenameBasedFilter implements FileFilter {

    private final List<String> includedFilenames;
    private final List<String> excludedFilenames;

    public FilenameBasedFilter(String includedFilenames, String excludedFilenames) {
        this.includedFilenames = convert(includedFilenames);
        this.excludedFilenames = convert(excludedFilenames);
    }

    @Override
    public boolean isFileAllowed(String filename) {
        return hasNoFilenames() || (isFilenameIncluded(filename) && isFilenamedNotExcluded(filename));
    }

    private boolean hasNoFilenames() {
        return includedFilenames.isEmpty() && excludedFilenames.isEmpty();
    }

    private boolean isFilenameIncluded(String filename) {
        AntPathMatcher matcher = new AntPathMatcher();
        for (String includePattern: includedFilenames) {
            if (matcher.match((includePattern), filename)) {
                return true;
            }
        }
        return includedFilenames.isEmpty();
    }

    private boolean isFilenamedNotExcluded(String filename) {
        AntPathMatcher matcher = new AntPathMatcher();
        for (String excludePattern: excludedFilenames) {
            if (matcher.match(excludePattern, filename)) {
                return false;
            }
        }
        return true;
    }

    private List<String> convert(String commaSepearatedString) {
        if (commaSepearatedString == null || commaSepearatedString.equals("")) {
            return Collections.emptyList();
        }

        ArrayList<String> result = new ArrayList<>();
        for (String s : Splitter.on(',').omitEmptyStrings().trimResults().split(commaSepearatedString)) {
            result.add(s);
        }
        return result;
    }
}
