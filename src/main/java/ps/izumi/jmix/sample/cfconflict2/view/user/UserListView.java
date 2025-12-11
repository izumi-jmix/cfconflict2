package ps.izumi.jmix.sample.cfconflict2.view.user;

import ps.izumi.jmix.sample.cfconflict2.entity.User;
import ps.izumi.jmix.sample.cfconflict2.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;

@Route(value = "users", layout = MainView.class)
@ViewController(id = "User.list")
@ViewDescriptor(path = "user-list-view.xml")
@LookupComponent("usersDataGrid")
@DialogMode(width = "64em")
public class UserListView extends StandardListView<User> {
}