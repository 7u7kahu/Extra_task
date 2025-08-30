package kg.geeks.game.players;

import java.util.Random;

public class Gambling extends Hero {
    private static final Random random = new Random();

    public Gambling(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.GAMBLING);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        int dice1 = random.nextInt(6) + 1;
        int dice2 = random.nextInt(6) + 1;

        System.out.println(this.getName() + " бросил кости: " + dice1 + " и " + dice2);

        if (dice1 == dice2) {
            int damage = dice1 * dice2;
            boss.setHealth(boss.getHealth() - damage);
            System.out.println(this.getName() + " снял " + damage + " здоровья у босса!");
        } else {
            Hero randomHero;
            do {
                randomHero = heroes[random.nextInt(heroes.length)];
            } while (randomHero == this || randomHero.getHealth() <= 0);

            int damage = dice1 + dice2;
            randomHero.setHealth(randomHero.getHealth() - damage);
            System.out.println(this.getName() + " случайно отнял " + damage + " здоровья у " + randomHero.getName());
        }
    }
}
