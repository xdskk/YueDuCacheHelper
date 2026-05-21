package cc.zsakvo.yueduhchelper.model;

import java.io.Serializable;

/**
 * 书籍信息模型
 */
public class BookInfo implements Serializable {
    
    private String name;
    private String cachePath;
    private String cacheInfo;
    private int cacheNum;
    private String sourcePath;
    
    public String getSourcePath() {
        return sourcePath;
    }
    
    public void setSourcePath(String sourcePath) {
        this.sourcePath = sourcePath;
    }
    
    public int getCacheNum() { 
        return cacheNum; 
    }
    
    public void setCacheNum(int cacheNum) { 
        this.cacheNum = cacheNum; 
    }
    
    public String getCachePath() { 
        return cachePath; 
    }
    
    public String getCacheInfo() {
        return cacheInfo;
    }
    
    public void setCacheInfo(String cacheInfo) {
        this.cacheInfo = cacheInfo;
    }
    
    public void setCachePath(String cachePath) {
        this.cachePath = cachePath;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
}
