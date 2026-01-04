package builder;

import enums.Gender;

public class Heroes {
    private final String name;
    private final String region;
    private final Gender gender;

    private Heroes (BuilderHeroes builder) {
        this.name = builder.name;
        this.region = builder.region;
        this.gender = builder.gender;
    }

    public void showDetails() {
        System.out.format("%s - %s - %s",
                region != null ? region : "<No region>",
                name != null ? name : "<No name>",
                gender != null ? gender : "<No gender>"
                );
    }

    public static class BuilderHeroes {
        String name;
        String region;
        Gender gender;

        public String getName() {
            return name;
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
