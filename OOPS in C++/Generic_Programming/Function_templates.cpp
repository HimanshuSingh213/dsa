#include <iostream>
using namespace std;

template<typename T>
T add(T r, T s){
    return r + s;
}

int main() {
    int x = 10, y = 20;
    float a = 10.87, b = 11.13;
    string n = "Himanshu", o = " Singh";

    cout << add(a, b) << endl;
    cout << add(x, y) << endl;
    cout << add(n, o) << endl;

    
    return 0;
}