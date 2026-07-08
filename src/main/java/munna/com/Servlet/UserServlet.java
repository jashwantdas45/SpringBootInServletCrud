package munna.com.Servlet;
import java.util.List;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import munna.com.Modal.User;
import munna.com.service.UserService;

import java.awt.*;
import java.io.IOException;

@WebServlet("/Users")
public class UserServlet extends HttpServlet {
    public UserService userService = new UserService();
    @Override
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {
        Integer id  = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        if(id==null||name==null||email==null||password==null){
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\n" +"\"message\" : \"User some fild\"\n" +

                            "}"
            );
        }
          User user  = new User(id,name,email,password);

        User createUser = userService.createUser(user);
        response.setStatus(201);
        response.setContentType("application/json");
        response.getWriter().write(
                "{\n" +"\"message\" : \"User add succefuly\"\n" +

                        "}"
        );

    }
    @Override
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response) throws IOException {
        String idParm = request.getParameter("id");
        if(idParm==null){

         List<User> users  = userService.getAllUser();
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write(usersToJson(users));
          }
        Integer id = Integer.parseInt(idParm);
        User userRes  = userService.getUserById(id);
        if(userRes==null){
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write(userToJson(userRes));
        }
        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write(userToJson(userRes));
    }
    @Override
    public void doPut(HttpServletRequest httpServletRequest,
                      HttpServletResponse httpServletResponse){

    }
    @Override
    public void doDelete(HttpServletRequest httpServletRequest,
                         HttpServletResponse httpServletResponse){

    }
    private String userToJson(User user){
  return "\"id\":"+user.getId()+",\n" +
          "\"name\":"+user.getName()+"\",\n" + "\n" +
          " \"email\":"+user.getEmail()+",\n" +
          " \"password\":"+user.getPassword()+"\"";
    }

    private String usersToJson(List<User> users){
        StringBuilder builder = new StringBuilder();
        builder.append("[");
        for(int i=0;i<users.size();i++){
            builder.append(userToJson(users.get(i)));
            if(i < users.size()-1){
                builder.append(",");
            }

        }
        builder.append("]");
        return builder.toString();
    }


}
