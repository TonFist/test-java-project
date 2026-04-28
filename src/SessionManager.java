/**
 * SessionManager - Singleton Pattern Implementation
 * 
 * Đảm bảo chỉ có một instance duy nhất của SessionManager trong suốt ứng dụng.
 * Quản lý thông tin phiên làm việc của người dùng.
 */
public class SessionManager {
    // Static instance - được tạo một lần duy nhất
    private static SessionManager instance;
    
    // Thông tin phiên làm việc
    private String currentUser;
    private long loginTime;
    private boolean isLoggedIn;
    
    /**
     * Constructor private - ngăn tạo instance trực tiếp từ bên ngoài
     */
    private SessionManager() {
        this.currentUser = null;
        this.loginTime = 0;
        this.isLoggedIn = false;
    }
    
    /**
     * Phương thức để lấy instance duy nhất (Thread-safe)
     * 
     * @return instance duy nhất của SessionManager
     */
    public static synchronized SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }
    
    /**
     * Truy cập Singleton bằng cách khác (Eager Initialization)
     * Nếu muốn khởi tạo ngay khi class được load
     */
    // private static final SessionManager instance = new SessionManager();
    // public static SessionManager getInstance() {
    //     return instance;
    // }
    
    /**
     * Đăng nhập người dùng
     * 
     * @param username tên người dùng
     */
    public void login(String username) {
        this.currentUser = username;
        this.loginTime = System.currentTimeMillis();
        this.isLoggedIn = true;
    }
    
    /**
     * Đăng xuất người dùng
     */
    public void logout() {
        this.currentUser = null;
        this.loginTime = 0;
        this.isLoggedIn = false;
    }
    
    /**
     * Kiểm tra xem người dùng đã đăng nhập hay chưa
     * 
     * @return true nếu đã đăng nhập, false nếu chưa
     */
    public boolean isLoggedIn() {
        return isLoggedIn;
    }
    
    /**
     * Lấy tên người dùng hiện tại
     * 
     * @return tên người dùng
     */
    public String getCurrentUser() {
        return currentUser;
    }
    
    /**
     * Lấy thời gian đăng nhập (milliseconds)
     * 
     * @return timestamp của lần đăng nhập
     */
    public long getLoginTime() {
        return loginTime;
    }
    
    /**
     * Lấy thời gian phiên làm việc (tính bằng giây)
     * 
     * @return số giây từ khi đăng nhập
     */
    public long getSessionDuration() {
        if (!isLoggedIn) {
            return 0;
        }
        return (System.currentTimeMillis() - loginTime) / 1000;
    }
    
    /**
     * Kiểm tra tính duy nhất của Singleton
     * Không nên override phương thức clone() để tránh tạo còn instance
     */
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Singleton không thể được clone!");
    }
    
    /**
     * Phương thức thông tin (để debug)
     */
    @Override
    public String toString() {
        return "SessionManager{" +
                "currentUser='" + currentUser + '\'' +
                ", loginTime=" + loginTime +
                ", isLoggedIn=" + isLoggedIn +
                ", sessionDuration=" + getSessionDuration() + "s" +
                '}';
    }
}
