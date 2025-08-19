#include <iostream>

using namespace std;

int main()
{
    int target = 9;
    int nums[] = {2,7,8,1,0,7};

    for(int i=0;i<sizeof(nums)/sizeof(int);i++)
    {
        int current_index = 0;
        for(int j=0;sizeof(nums)/sizeof(int);j++)
        {
            int sum = nums[current_index]+nums[j];
            if(sum == target)
            {
                cout<<"Solution: ["<<current_index<<","<<j<<"]"<<endl;
            }
        }
    }
}