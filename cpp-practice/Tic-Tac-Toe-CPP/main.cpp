#include <iostream>
#include <limits>
using namespace std;

// Tic-Tac-Toe Board
char board[3][3] = {
    {'1', '2', '3'},
    {'4', '5', '6'},
    {'7', '8', '9'}};

// Current Player
char currentPlayer = 'X';

// Display Board
void displayBoard()
{

    cout << "\n===== TIC TAC TOE =====\n\n";

    for (int i = 0; i < 3; i++)
    {

        cout << " ";

        for (int j = 0; j < 3; j++)
        {

            cout << board[i][j];

            if (j < 2)
            {
                cout << " | ";
            }
        }

        cout << endl;

        if (i < 2)
        {
            cout << "---+---+---\n";
        }
    }

    cout << endl;
}

// Check Winner
bool checkWinner()
{

    // Check Rows
    for (int i = 0; i < 3; i++)
    {

        if (board[i][0] == board[i][1] &&
            board[i][1] == board[i][2])
        {

            return true;
        }
    }

    // Check Columns
    for (int i = 0; i < 3; i++)
    {

        if (board[0][i] == board[1][i] &&
            board[1][i] == board[2][i])
        {

            return true;
        }
    }

    // Check Diagonals
    if (board[0][0] == board[1][1] &&
        board[1][1] == board[2][2])
    {

        return true;
    }

    if (board[0][2] == board[1][1] &&
        board[1][1] == board[2][0])
    {

        return true;
    }

    return false;
}

// Check Draw
bool checkDraw()
{

    for (int i = 0; i < 3; i++)
    {

        for (int j = 0; j < 3; j++)
        {

            if (board[i][j] != 'X' &&
                board[i][j] != 'O')
            {

                return false;
            }
        }
    }

    return true;
}

// Player Move
void playerMove()
{

    int choice;

    while (true)
    {

        cout << "Player " << currentPlayer
             << ", enter position (1-9): ";

        if (!(cin >> choice))
        {

            cout << "Invalid input! Enter a number.\n";

            cin.clear();

            cin.ignore(
                numeric_limits<streamsize>::max(), '\n');

            continue;
        }

        if (choice < 1 || choice > 9)
        {

            cout << "Invalid position! Try again.\n";
            continue;
        }

        int row = (choice - 1) / 3;
        int col = (choice - 1) % 3;

        if (board[row][col] == 'X' ||
            board[row][col] == 'O')
        {

            cout << "Position already taken!\n";
            continue;
        }

        board[row][col] = currentPlayer;

        break;
    }
}

// Switch Player
void switchPlayer()
{

    if (currentPlayer == 'X')
    {
        currentPlayer = 'O';
    }
    else
    {
        currentPlayer = 'X';
    }
}

// Main Function
int main()
{

    cout << "Welcome to Tic-Tac-Toe Game!\n";

    while (true)
    {

        displayBoard();

        playerMove();

        if (checkWinner())
        {

            displayBoard();

            cout << "Player " << currentPlayer
                 << " Wins! Congratulations!\n";

            break;
        }

        if (checkDraw())
        {

            displayBoard();

            cout << "Game Draw!\n";

            break;
        }

        switchPlayer();
    }

    cout << "\nThanks for playing!\n";

    return 0;
}