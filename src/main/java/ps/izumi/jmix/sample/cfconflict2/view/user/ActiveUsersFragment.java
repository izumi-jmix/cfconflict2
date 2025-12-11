package ps.izumi.jmix.sample.cfconflict2.view.user;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import io.jmix.flowui.fragment.Fragment;
import io.jmix.flowui.fragment.FragmentDescriptor;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.view.Subscribe;
import io.jmix.flowui.view.Target;
import io.jmix.flowui.view.View;
import io.jmix.flowui.view.ViewComponent;
import ps.izumi.jmix.sample.cfconflict2.entity.User;

@FragmentDescriptor("active-users-fragment.xml")
public class ActiveUsersFragment extends Fragment<VerticalLayout> {

    @ViewComponent
    private CollectionLoader<User> activeUsersDl;

    @Subscribe(target = Target.HOST_CONTROLLER)
    public void onHostBeforeShow(final View.BeforeShowEvent event) {
        activeUsersDl.load();
    }
}