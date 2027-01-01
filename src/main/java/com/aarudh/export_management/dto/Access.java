package com.aarudh.export_management.dto;

import java.util.List;
import java.util.Set;

public final class Access {
    private Access() {}

    public enum Permission {
        CONFIGURE_WORKFLOW, MANAGE_USERS, CREATE_CUSTOMER, EDIT_CUSTOMER
    }

    public record Session(String username, Set<String> roles, Set<Permission> permissions, String csrfToken) {}
    public record Role(String name, Set<Permission> permissions, boolean builtIn, long version) {}
    public record Account(String username, Set<String> roles, boolean enabled, long version) {}
    public record Directory(List<Account> users, List<Role> roles) {}
    public record SaveAccount(String username, Set<String> roles, boolean enabled, String password, Long version) {
        @Override
        public String toString() {
            return "SaveAccount[username=" + username + "]";
        }
    }
    public record SaveRole(String name, Set<Permission> permissions, Long version) {}
}
