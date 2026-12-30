class Book{
    private int pageNum;

    void setpageNum(int pageNo){
         pageNum = pageNo;
    }
     int getpageNum() {
        return pageNum;
    }

    void display(){
        System.out.println("Page number is : "+pageNum);
    }
}

public class LaunchEncp {
    public static void main(String[] args) {
      Book book = new Book();

         book.setpageNum(5);
         System.out.println(book.getpageNum());
          book.display();
    }
}
