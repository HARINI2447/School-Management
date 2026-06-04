import java.util.*;
class Student
{
    String studname;
    int SId;
    Student(String Sname,int Sid)
    {
        this.studname=Sname;
        this.SId=Sid;
    }
    
}
class course{
    String subj;
    course(String subj)
    {
        this.subj=subj;
    }
}
class Teacher{
    String teacher;
    Teacher(String teacher)
    {
        this.teacher=teacher;
    }
}

public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		HashSet<Student> Hs=new HashSet<>();
		LinkedHashSet<course> Ls=new LinkedHashSet<>();
		TreeSet<Teacher> ts =
    new TreeSet<>((a, b) ->
        a.teacher.compareToIgnoreCase(b.teacher));
		int n;
		do{
		    System.out.println("----School Management Menu----");
		System.out.println("1.Add Student\n2.Remove Student\n3.View Student\n4.Add Course\n5.View Course\n6.Add Teacher\n7.View Teacher\n8.Exit");
		System.out.println("Choose an option:");
		n=sc.nextInt();
		 switch(n)
		    {
		        case 1:
		            System.out.println("Enter the Name:");
		            String s1=sc.next();
		            System.out.println("Enter the ID:");
		            int s2=sc.nextInt();
		            Hs.add(new Student(s1,s2));
		            System.out.println(s1 +  "Added Successfully");
		            break;
		        case 2:
                    System.out.println("Enter the Student Name to Remove:");
                     String rem = sc.next();
                    for (Student stud : Hs) {
                    if (stud.studname.equalsIgnoreCase(rem)) 
                    {
                        Hs.remove(stud);
                        System.out.println( rem +  "Removed Successfully");
                        break;
                    }
                    }
                    break;
		            case 3:
		                if(Hs.isEmpty())
		                {
		                    System.out.println("No Students are Available");
		                }
		                for(Student stud:Hs)
		                {
		                    System.out.printf("%-2s %-2d\n",stud.studname,stud.SId);
		                }
		                break;
		                case 4:
		                    System.out.println("Enter the course:");
		                    String s3=sc.next();
		                    Ls.add(new course(s3));
		                    System.out.println( s3 +  "Added Successfully");
		                    break;
		                    case 5:
		                        for(course crs:Ls)
		                        {
		                            System.out.printf("%-10s\n", crs.subj);
		                        }
		                        break;
		                        case 6:
		                            System.out.println("Enter the Teacher Name:");
		                            String s4=sc.next();
		                            ts.add(new Teacher(s4));
		                            System.out.println(s4 + "Added Successfully");
		                            break;
		                            case 7:
		                                for(Teacher tea:ts)
		                                {
		                                     System.out.printf("%-10s\n",tea.teacher);
		                                }
		                                break;
		                                case 8:
		                                   default:
		                                   System.out.println("exit");
		                                   break;
		    }
		}while(n!=8);
	}
}