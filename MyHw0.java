import java.util.*; 
import java.util.AbstractMap.SimpleEntry;

public class MyHw0 {
	public static void main(String[] args) {
		LinkedHashMap<Integer, KeyInfo> data = 
				new LinkedHashMap<Integer, KeyInfo>();
		Vector<SimpleEntry<Integer, Integer> > pairs = 
				new Vector<SimpleEntry<Integer, Integer> >();  

		Scanner scanner = new Scanner(System.in);
		while (scanner.hasNextLine()) {
			String inputLine = scanner.nextLine();
			int first = getFirstNumber(inputLine);
			int second = getSecondNumber(inputLine);

			pairs.add(new SimpleEntry<Integer, Integer>(first, second));

			KeyInfo keyInfo = data.get(first);
			if (keyInfo != null) {
				keyInfo.insert_value(second);
			}
			else {
				KeyInfo newKeyInfo = new KeyInfo(second);
				data.put(first, newKeyInfo);
			}
		}
		scanner.close();	

		for (SimpleEntry<Integer, Integer> pair : pairs) {
			Integer first = pair.getKey();
			Integer second = pair.getValue();
			KeyInfo keyInfo = data.get(pair.getKey());
	
			int index = keyInfo.getIndex(second);
			int uniqueSize = keyInfo.getSize();
	
			System.out.println(first + "|" + second + "[" + index + " of " +
					uniqueSize + "]");
		}	
	}

	static int getFirstNumber(String line) {
		return Integer.parseInt(line.substring(0, line.indexOf("|")));
	}
	
	static int getSecondNumber(String line) {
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