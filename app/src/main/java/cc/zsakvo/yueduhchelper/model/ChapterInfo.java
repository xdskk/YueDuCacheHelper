package cc.zsakvo.yueduhchelper.model;

/**
 * 章节信息模型
 */
public class ChapterInfo {

    private String chapterInfo;
    private boolean isChecked;

    public ChapterInfo(String chapterInfo, boolean isChecked) {
        this.chapterInfo = chapterInfo;
        this.isChecked = isChecked;
    }

    public void setChapterInfo(String chapterInfo) {
        this.chapterInfo = chapterInfo;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public String getChapterInfo() {
        return chapterInfo;
    }

    public boolean isChecked() {
        return isChecked;
    }
}
