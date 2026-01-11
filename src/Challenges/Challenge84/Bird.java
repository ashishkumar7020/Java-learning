package Challenges.Challenge84;

public abstract  class Bird implements flyable{

      private final String breed;

    public Bird(String breed) {
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }


}
