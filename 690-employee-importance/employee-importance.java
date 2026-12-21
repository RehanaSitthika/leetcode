/*
// Definition for Employee.
class Employee {
    public int id;
    public int importance;
    public List<Integer> subordinates;
};
*/

class Solution {
    public int getImportance(List<Employee> employees, int id) {
        int sum=0;
        for(Employee e:employees){
            if(e.id==id){
                sum=e.importance;
                for(int sub:e.subordinates){
                        sum+=getImportance(employees,sub);
                }
                break;
            }
        }
        return sum;
    }
}