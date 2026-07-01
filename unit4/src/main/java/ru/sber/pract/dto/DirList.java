package ru.sber.pract.dto;

import java.util.Collections;
import java.util.List;

public class DirList {
    private String curPath;
    private String parentPath;
    private List<FileInf> files;
    private String errMessage;

    private DirList (String curPath, String parentPath, List<FileInf> files, String errMessage){
        this.curPath = curPath;
        this.parentPath = parentPath;
        this.files = files;
        this.errMessage = errMessage;
    }
    public static DirList success(String currentPath, String parentPath, List<FileInf> files) {
        return new DirList(currentPath, parentPath, files, null);
    }

    public static DirList error(String currentPath, String parentPath, String errMessage) {
        return new DirList(currentPath, parentPath, Collections.emptyList(), errMessage);
    }

    public String getCurPath() {
        return curPath;
    }

    public String getParentPath() {
        return parentPath;
    }

    public List<FileInf> getFiles() {
        return files;
    }

    public String getErrorMessage() {
        return errMessage;
    }

    public boolean hasError() {
        return errMessage != null;
    }

    public boolean hasParent() {
        return parentPath != null;
    }
}
