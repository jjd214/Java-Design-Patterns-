package builder;

import enums.Gender;
import enums.Role;

public class Heroes {
    private final String name;
    private final String region;

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public Gender getGender() {
        return gender;
    }

    public Role getRole() {
        return role;
    }

    private final Gender gender;
    private final Role role;

    private Heroes (BuilderHeroes builder) {
        this.name = builder.name;
        this.region = builder.region;
        this.gender = builder.gender;
        this.role = builder.role;
    }

    public void showDetails() {
        System.out.format("%s - %s - %s - (%s) Lane \n",
                region != null ? region : "<No region>",
                name != null ? name : "<No name>",
                gender != null ? gender : "<No gender>",
                role != null ? role : "<No role>"
                );
    }

    public static class BuilderHeroes {
        String name;
        String region;
        Gender gender;
        Role role;

        public String getName() {
            return name;
        }

        public Role getRole() {
            return role;
        }

        public BuilderHeroes setRole(Role role) {
            this.role = role;
            return this;
        }

        public BuilderHeroes setName(String name) {
            this.name = name;
            return this;
        }

        public String getRegion() {
            return region;
        }

        public BuilderHeroes setRegion(String region) {
            this.region = region;
            return this;
        }

        public Gender getGender() {
            return gender;
        }

        public BuilderHeroes setGender(Gender gender) {
            this.gender = gender;
            return this;
        }

        public Heroes build () {
            return new Heroes(this);
        }
    }
}
