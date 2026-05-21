package cc.zsakvo.yueduhchelper.constant;

/**
 * 应用常量定义
 */
public class AppConstants {
    
    private AppConstants() {
        // 私有构造函数，防止实例化
    }
    
    // ==================== 路径常量 ====================
    
    /**
     * 默认缓存目录
     */
    public static final String DEFAULT_CACHE_PATH = "/Android/data/com.gedoor.monkeybook/cache/book_cache/";
    
    /**
     * 默认备份目录
     */
    public static final String DEFAULT_BACKUP_PATH = "/YueDu/";
    
    /**
     * 默认导出目录
     */
    public static final String DEFAULT_EXPORT_PATH = "/Documents/YueDuTXT/";
    
    // ==================== SharedPreferences 键名 ====================
    
    /**
     * 首次运行标志
     */
    public static final String SP_KEY_IS_FIRST = "isFirst";
    
    /**
     * 自动删除标志
     */
    public static final String SP_KEY_AUTO_DEL = "cs_auto_del";
    
    /**
     * 缓存路径
     */
    public static final String SP_KEY_CACHE_PATH = "cachePath";
    
    /**
     * 备份路径
     */
    public static final String SP_KEY_BACKUP_PATH = "backupPath";
    
    /**
     * 输出路径
     */
    public static final String SP_KEY_OUTPUT_PATH = "outPath";
    
    // ==================== Intent 键名 ====================
    
    /**
     * 书籍对象
     */
    public static final String INTENT_KEY_BOOK = "book";
    
    /**
     * 缓存路径
     */
    public static final String INTENT_KEY_CACHE_PATH = "cp";
    
    /**
     * 章节路径列表
     */
    public static final String INTENT_KEY_CHAPTER_PATHS = "cps";
    
    /**
     * 缓存文件路径
     */
    public static final String INTENT_KEY_CACHE_FILE_PATH = "cfp";
    
    // ==================== 文件扩展名 ====================
    
    /**
     * 缓存文件扩展名
     */
    public static final String FILE_EXTENSION_CACHE = ".nb";
    
    /**
     * 文本文件扩展名
     */
    public static final String FILE_EXTENSION_TXT = ".txt";
    
    /**
     * JSON 文件扩展名
     */
    public static final String FILE_EXTENSION_JSON = ".json";
    
    // ==================== 同步类型 ====================
    
    /**
     * 自动备份扫描
     */
    public static final int SYNC_TYPE_AUTO_BACKUP = 0;
    
    /**
     * 手动备份扫描
     */
    public static final int SYNC_TYPE_MANUAL_BACKUP = 1;
    
    /**
     * 缓存扫描
     */
    public static final int SYNC_TYPE_CACHE = 2;
    
    // ==================== 导出类型 ====================
    
    /**
     * 导出为 TXT
     */
    public static final int EXPORT_TYPE_TXT = 0;
    
    /**
     * 导出为 Epub
     */
    public static final int EXPORT_TYPE_EPUB = 1;
    
    // ==================== 请求码 ====================
    
    /**
     * 导出请求码
     */
    public static final int REQUEST_CODE_EXPORT = 0;
    
    // ==================== 文件名 ====================
    
    /**
     * 自动备份文件名
     */
    public static final String FILE_NAME_AUTO_BACKUP = "myBookShelf.json";
    
    /**
     * 手动备份文件名
     */
    public static final String FILE_NAME_BACKUP = "myBookShelf.json";
    
    /**
     * SharedPreferences 名称
     */
    public static final String SP_NAME_SETTINGS = "settings";
}
