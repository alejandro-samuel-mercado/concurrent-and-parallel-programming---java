package tp8.punto_cinco;

import java.math.BigInteger;

public class Task {
	public final BigInteger result;
    public final String threadName;
    
    public Task(BigInteger result, String threadName) {
        this.result = result;
        this.threadName = threadName;
    }
}
