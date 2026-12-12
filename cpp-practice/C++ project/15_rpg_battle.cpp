#include <iostream>
#include <string>
#include <cstdlib>
#include <ctime>
using namespace std;

struct Character {
    string name;
    int hp, maxHp, attack, defense;
};

int damage(Character &a, Character &b) {
    int dmg = a.attack - b.defense + (rand() % 5 - 2);
    if (dmg < 1) dmg = 1;
    b.hp -= dmg;
    if (b.hp < 0) b.hp = 0;
    return dmg;
}

int main() {
    srand(time(0));
    Character hero = {"Hero", 50, 50, 12, 4};
    Character enemy = {"Goblin", 40, 40, 10, 3};

    while (hero.hp > 0 && enemy.hp > 0) {
        cout << "\n" << hero.name << " HP: " << hero.hp << "/" << hero.maxHp;
        cout << " | " << enemy.name << " HP: " << enemy.hp << "/" << enemy.maxHp << "\n";
        cout << "1. Attack  2. Heal  3. Defend: ";
        int choice; cin >> choice;

        if (choice == 1) {
            int d = damage(hero, enemy);
            cout << hero.name << " attacks for " << d << " damage!\n";
        } else if (choice == 2) {
            hero.hp += 10; if (hero.hp > hero.maxHp) hero.hp = hero.maxHp;
            cout << hero.name << " heals 10 HP!\n";
        } else {
            cout << hero.name << " defends!\n";
            hero.defense += 3;
        }
        if (enemy.hp <= 0) break;
        int d = damage(enemy, hero);
        cout << enemy.name << " attacks for " << d << " damage!\n";
        hero.defense = 4;
    }
    if (hero.hp > 0) cout << "\nVictory!\n";
    else cout << "\nDefeat!\n";
    return 0;
}