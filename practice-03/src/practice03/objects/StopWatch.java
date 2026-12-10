package practice03.objects;

public class StopWatch {
    private long startTime;
    private long endTime;

    public StopWatch() {
        start();
    }

    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public final void start() {
        startTime = System.nanoTime();
        endTime = startTime;
    }

    public void stop() {
        endTime = System.nanoTime();
    }

    public long getElapsedTime() {
        return (endTime - startTime) / 1_000_000;
    }
}
