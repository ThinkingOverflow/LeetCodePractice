package java.org.example.designPattern;

/**
 * 单例设计模式
 *
 * @author ThinkingOverflow
 * @date 2025/10/16
 */
public class Singleton {

    private Singleton() {
        // 防止通过反射破解
        if (SingletonHolder.instance != null) {
            throw new RuntimeException("单例已被破坏！");
        }
    }

    // 静态内部类，只有在使用时才加载
    private static class SingletonHolder {
        private static final Singleton instance = new Singleton();
    }

    public static Singleton getInstance() {
        return SingletonHolder.instance;
    }

    /**
     * 防止序列化破解单例，反序列化时会优先调用这个方法返回实例
     * @return
     */
    private Object readResolve() {
        return SingletonHolder.instance;
    }

}
