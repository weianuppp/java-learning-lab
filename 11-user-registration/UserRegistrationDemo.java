import java.util.ArrayList;
import java.util.List;

public class UserRegistrationDemo {
    public static void main(String[] args) {
        UserRegistrationService service = new UserRegistrationService();
        service.initialize();
        service.addUser(new User("13987223644", "123456"));
        service.queryUser("13987223644");
        service.queryUser("13987223655");
        service.deleteUser("13987223644");
        service.queryUser("13987223644");
    }
}

class User {
    private final String userName;
    private String password;

    public User(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "用户名:" + userName + ", 密码: " + password;
    }
}

class UserRegistrationService {
    private final List<User> users = new ArrayList<>();

    public void initialize() {
        users.add(new User("13987223611", "123456"));
        users.add(new User("13987223622", "123456"));
        users.add(new User("13987223633", "123456"));
        System.out.println("初始化数据成功");
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("添加成功");
        System.out.println("添加的用户信息:" + user);
    }

    public void queryUser(String userName) {
        for (User user : users) {
            if (user.getUserName().equals(userName)) {
                System.out.println("查询的用户信息:" + user);
                return;
            }
        }
        System.out.println("查询的用户不存在");
    }

    public void deleteUser(String userName) {
        for (User user : users) {
            if (user.getUserName().equals(userName)) {
                users.remove(user);
                System.out.println("删除成功");
                System.out.println("删除的用户信息:" + user);
                return;
            }
        }
        System.out.println("删除的用户不存在");
    }

    public void printUsers() {
        for (User user : users) {
            System.out.println(user);
        }
    }
}
