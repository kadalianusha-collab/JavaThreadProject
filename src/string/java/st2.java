package string.java;

class BuilderTask extends Thread {

    static StringBuilder sb = new StringBuilder("Java");

    public void run() {
        synchronized (sb) {
            for (int i = 0; i < 3; i++) {
                sb.append("X");
            }
        }
    }

    public static void main(String[] args) throws Exception {

        BuilderTask t1 = new BuilderTask();
        BuilderTask t2 = new BuilderTask();

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("StringBuilder Output: " + sb);
    }
}

