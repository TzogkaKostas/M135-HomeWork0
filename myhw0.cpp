#include <iostream>
#include <string>
#include <unordered_map>
#include <vector>

using namespace std;

int get_first_number(string line) {
	return stoi(line.substr(0, line.find("|")));
}

int get_second_number(string line) {
	return stoi(line.substr(line.find("|") + 1, line.size()));
}

class Key_info {
public:
	Key_info(int second) {
		unique_size = 1;
		current_index = 1;
		second_indices[second] = current_index;
		current_index++;
	}

	void insert_value(int second) {
 		auto itr = second_indices.find(second);
		if (itr == second_indices.end()) {
			second_indices[second] = current_index;
			current_index++;
			unique_size++;
		}
	}

	int get_index(int second) {
 		auto itr = second_indices.find(second);
		if (itr != second_indices.end()) {
			return itr->second;
		}
		else {
			return -1;
		}
	}

	int get_unique_size() {
		return unique_size;
	}

private:
	unordered_map <int, int> second_indices;
	int unique_size;
	int current_index;
};


int main () {
	string input_line;
	unordered_map <int, Key_info*> data;
	vector <pair<int, int>> pairs;

	int first, second;
	Key_info* key_info;
	while (getline(cin, input_line)) {
		first = get_first_number(input_line);
		second = get_second_number(input_line);

		pairs.push_back({first, second});

 		auto itr = data.find(first);
		if (itr != data.end()) {
			itr->second->insert_value(second);
		}
		else {
			key_info = new Key_info(second);
			data[first] = key_info;
		}
	}

	int index, unique_size;
	for (auto number_pair : pairs) {
		key_info = data[number_pair.first];

		index = key_info->get_index(number_pair.second);
		unique_size = key_info->get_unique_size();

		cout << number_pair.first << "|" << number_pair.second << "["
			 << index << " of "<< unique_size << "]"<< endl;
	}

	for(auto data_pair : data) {
		delete data_pair.second;
	}

	return 0;
}
