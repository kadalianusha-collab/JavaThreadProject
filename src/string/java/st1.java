package string.java;

class BufferTask extends Thread {

    static StringBuffer sb = new StringBuffer("Java");

    public void run() {
        for (int i = 0; i < 3; i++) {
            sb.append("X");
        }
    }

    public static void main(String[] args) throws Exception {

        BufferTask t1 = new BufferTask();
        BufferTask t2 = new BufferTask();

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("StringBuffer Output: " + sb);
    }
}

