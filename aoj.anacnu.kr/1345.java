import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringTokenizer st;
	static String next() throws Exception {
		while(st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
		return st.nextToken();
	}
	static int nextInt() throws Exception { return Integer.valueOf(next()); }
	static long nextLong() throws Exception { return Long.valueOf(next()); }
	static double nextDouble() throws Exception { return Double.valueOf(next()); }
	public static void main(String[] args) throws Exception {
		int x=nextInt(), y=nextInt(), t=nextInt();
		int res=100-x*t+y*(t/2);
		bw.write(res+"\n"+(res>50 ? "PASS" : "FAIL"));
		bw.close();
	}
}