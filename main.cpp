#include <iostream>
#include <unordered_map>
using namespace std;

struct Par {
    long long balance, residuo;

    bool operator==(const Par& otro) const {
        return balance == otro.balance &&
               residuo == otro.residuo;
    }
};

struct sh {
    size_t operator()(const Par& p) const {
        return hash<long long>()(p.balance) ^
              (hash<long long>()(p.residuo) << 1);
    }
};

int main() {
    int n;
    long long k, suma = 0, balance = 0, respuesta = 0;

    cin >> n >> k;

    unordered_map<Par, long long, sh> freq;
    freq.reserve(n + 1);

    freq[{0, 0}] = 1;

    for (int i = 0; i < n; i++) {
        long long x;
        cin >> x;

        suma = (suma + x) % k;
        balance += (x % 2 == 0) ? 1 : -1;

        Par actual = {balance, suma};

        respuesta += freq[actual];
        freq[actual]++;
    }

    cout << respuesta << endl;

    return 0;
}