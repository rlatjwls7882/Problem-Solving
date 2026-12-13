#include<bits/stdc++.h>
using namespace std;

int main() {
    cin.tie(0)->sync_with_stdio(0);
    int x, y, t; cin >> x >> y >> t;
    int res=100-x*t+y*(t/2);
    cout << res << '\n' << (res>50 ? "PASS" : "FAIL");
}