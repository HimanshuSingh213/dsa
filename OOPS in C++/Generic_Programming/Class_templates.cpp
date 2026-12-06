#include <iostream>
using namespace std;

template<typename T>
class Box{
    T value;

    public:
    Box(T  v){
        this->value = v;
    }

    T getValue(){
        return value;
    }
};

int main() {

    Box<const char*> b1("Himanshu Singh");
    Box b2(10.78);
    Box b3(10);
    Box<bool> b4(true);

    cout << b1.getValue() << endl;
    cout << b2.getValue() << endl;
    cout << b3.getValue() << endl;
    cout << b4.getValue() << endl;

    return 0;
}