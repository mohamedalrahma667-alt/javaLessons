import java.io.*;

public class P5 {
    public static void main(String[] args) {
        try {
            String fileName = "student.txt";
            
            
            // الكتابة في الملف
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            writer.write("Name : Mohamed");
            writer.write("Roll Number : 2025106");
            writer.newLine();
            writer.close();

            // القراءة من الملف (تم تصحيح الأخطاء هنا)
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close(); // إغلاق القارئ لتحرير موارد الجهاز
            
        } catch (Exception e) {
            e.printStackTrace();
            
        }
    }
}
