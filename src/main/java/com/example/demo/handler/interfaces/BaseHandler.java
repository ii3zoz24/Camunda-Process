package com.example.demo.handler.interfaces;

import com.example.demo.enums.Role;
import com.example.demo.singleton.DatabaseConnection;
import lombok.Getter;

@Getter
public abstract class BaseHandler implements RoleTemplate{

    protected Role role;
    protected final DatabaseConnection databaseConnection;

    public BaseHandler(Role role, DatabaseConnection databaseConnection) {
        this.role = role;
        this.databaseConnection = databaseConnection;
    }

    public boolean canHandle(Role role) {
        return this.role == role;
    }

    //Template Dp Method
    public final void process() {
        preProcess();
        handle();
        postProcess();
    }

//    protected void preProcess() {
//        System.out.println("Starting process for role: " + role);
//    }
//
//    public abstract void handle();
//
//    protected void postProcess() {
//        System.out.println("Finished process for role: " + role);
//    }
}

//    @Override
//    public void handle(User user, Role requiredRole){
//        if (user.getRoles().stream().anyMatch(r -> r.getName() == roleHandled())&& requiredRole==roleHandled()){
//            System.out.println("Handled by" + roleHandled()+": "+user.getUsername());
//        }else if (next!= null){
//            next.handle(user,requiredRole);
//        }else {
//            System.out.println("No handler for "+ user.getUsername());
//        }
//    }