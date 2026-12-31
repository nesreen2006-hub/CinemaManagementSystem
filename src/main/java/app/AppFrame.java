package app;
import repo.*; import ui.*; import javax.swing.*; import java.awt.*;
public class AppFrame extends JFrame {
 private final CardLayout rootLayout=new CardLayout();private final JPanel root=new JPanel(rootLayout);private final Database db=new Database("cinema.db");private final UserDao userDao=new UserDao(db);private final CinemaInventory inventory=new CinemaInventory();private final LoginPanel loginPanel;private final RegisterPanel registerPanel;private final DashboardPanel dashboardPanel;
 public AppFrame(){super("Cinema Management System");setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);setSize(960,650);setLocationRelativeTo(null);db.init();inventory.seedData();loginPanel=new LoginPanel(this,userDao);registerPanel=new RegisterPanel(this,userDao);dashboardPanel=new DashboardPanel(this,inventory);root.add(loginPanel,"LOGIN");root.add(registerPanel,"REGISTER");root.add(dashboardPanel,"DASHBOARD");setContentPane(root);showLogin();}
 public void showLogin(){rootLayout.show(root,"LOGIN");}public void showRegister(){rootLayout.show(root,"REGISTER");}public void showDashboard(int id,String username){dashboardPanel.setCurrentUser(id,username);rootLayout.show(root,"DASHBOARD");}
}
