import java.util.*; 
import java.util.AbstractMap.SimpleEntry;
import java.io.*;

public class MyHw0 {
	public static void main(String[] args) {
		BufferedReader bi = new BufferedReader(new InputStreamReader(System.in));
		String line;

		try {	
			while ((line = bi.readLine()) != null) {
				System.out.println(line + "!!");
			}
		}
		catch (IOException e) { }



		// LinkedHashMap<Integer, KeyInfo> data = 
		// 		new LinkedHashMap<Integer, KeyInfo>();
		// Vector<SimpleEntry<Integer, Integer> > pairs = 
		// 		new Vector<SimpleEntry<Integer, Integer> >();  

		// Scanner scanner = new Scanner(System.in);
		// String inputLine;
		// Integer first, second;
		// KeyInfo keyInfo;
		// while (scanner.hasNextLine()) {
		// 	inputLine = scanner.nextLine();
		// 	first = getFirstNumber(inputLine);
		// 	second = getSecondNumber(inputLine);

		// 	pairs.add(new SimpleEntry<Integer, Integer>(first, second));

		// 	keyInfo = data.get(first);
		// 	if (keyInfo != null) {
		// 		keyInfo.insert_value(second);
		// 	}
		// 	else {
		// 		keyInfo = new KeyInfo(second);
		// 		data.put(first, keyInfo);
		// 	}
		// }
		// scanner.close();	

		// int index, uniqueSize;
		// for (SimpleEntry<Integer, Integer> pair : pairs) {
		// 	first = pair.getKey();
		// 	second = pair.getValue();
		// 	keyInfo = data.get(pair.getKey());
	
		// 	index = keyInfo.getIndex(second);
		// 	uniqueSize = keyInfo.getSize();
	
		// 	System.out.println(first + "|" + second + "[" + index + " of " +
		// 			uniqueSize + "]");
		// }	
	}

	static Integer getFirstNumber(String line) {
		return Integer.parseInt(line.substring(0, line.indexOf("|")));
	}
	
	static Integer getSecondNumber(String line) {
		return Integer.parseInt(line.substring(line.indexOf("|") + 1, line.length()));
	}
}

class KeyInfo {
	public KeyInfo(int second) {
		size = 1;
		curIndex = 1;
		indices = new LinkedHashMap<Integer, Integer>();
		indices.put(second, curIndex);
		curIndex++;
	}
	
	void insert_value(int second) {
		Integer idx = indices.get(second);
		if (idx == null) {
			indices.put(second, curIndex);
			curIndex++;
			size++;
		}
	}
	
	Integer getIndex(int second) {
		Integer idx = indices.get(second);
		if (idx != null) {
			return idx;
		}
		else {
			return -1;
		}
	}
	
	int getSize() {
		return size;
	}

	LinkedHashMap<Integer, Integer> indices;
	int size;
	int curIndex;
}

import java.util.*; 
import java.util.AbstractMap.SimpleEntry;
import java.io.*;

public class MyHw0 {
	public static void main(String[] args) {
		LinkedHashMap<Integer, KeyInfo> data = 
				new LinkedHashMap<Integer, KeyInfo>();
		Vector<SimpleEntry<Integer, Integer> > pairs = 
				new Vector<SimpleEntry<Integer, Integer> >();  

		BufferedReader bi = new BufferedReader(new InputStreamReader(System.in));
		String inputLine;
		Integer first, second;
		KeyInfo keyInfo;
		try {	
			while ((inputLine = bi.readLine()) != null) {
				first = getFirstNumber(inputLine);
				second = getSecondNumber(inputLine);

				pairs.add(new SimpleEntry<Integer, Integer>(first, second));

				keyInfo = data.get(first);
				if (keyInfo != null) {
					keyInfo.insert_value(second);
				}
				else {
					keyInfo = new KeyInfo(second);
					data.put(first, keyInfo);
				}
			}
		}
		catch (IOException e) { }

		int index, uniqueSize;
		for (SimpleEntry<Integer, Integer> pair : pairs) {
			first = pair.getKey();
			second = pair.getValue();
			keyInfo = data.get(pair.getKey());
	
			index = keyInfo.getIndex(second);
			uniqueSize = keyInfo.getSize();
	
			System.out.println(first + "|" + second + "[" + index + " of " +
					uniqueSize + "]");
		}	
	}

	static Integer getFirstNumber(String line) {
		return Integer.parseInt(line.substring(0, line.indexOf("|")));
	}
	
	static Integer getSecondNumber(String line) {
		return Integer.parseInt(line.substring(line.indexOf("|") + 1, line.length()));
	}
}

class KeyInfo {
	public KeyInfo(int second) {
		size = 1;
		curIndex = 1;
		indices = new LinkedHashMap<Integer, Integer>();
		indices.put(second, curIndex);
		curIndex++;
	}
	
	void insert_value(int second) {
		Integer idx = indices.get(second);
		if (idx == null) {
			indices.put(second, curIndex);
			curIndex++;
			size++;
		}
	}
	
	Integer getIndex(int second) {
		Integer idx = indices.get(second);
		if (idx != null) {
			return idx;
		}
		else {
			return -1;
		}
	}
	
	int getSize() {
		return size;
	}

	LinkedHashMap<Integer, Integer> indices;
	int size;
	int curIndex;
}
