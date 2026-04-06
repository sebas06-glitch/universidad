using System;

class triqui
{
    static char[,] tablero = new char[3, 3];
    static char jugador = 'X';

    static void Main()
    {
        iniciartablero();
        int movimientos = 0;

        while (true)
        {
            mostrart();
            Console.WriteLine("Turno del jugador" + jugador + "fila y columna (0-2):");
            int fila = int.Parse(Console.ReadLine());
            int columna = int.Parse(Console.ReadLine());

            if (fila < 0 || fila > 2 || columna < 0 || columna > 2 || tablero[fila, columna] != ' ')
            {
                Console.WriteLine("Movimiento invalido");
                continue;
            }

            tablero[fila, columna] = jugador;
            movimientos++;

            if (ganador())
            {
                mostrart();
                Console.WriteLine("El jugador "  + jugador +  " ha ganado");
                break;
            }

            if (movimientos == 9)
            {
                mostrart();
                Console.WriteLine("Nadie gano");
                break;
            }

            jugador = (jugador == 'X') ? 'O' : 'X';
        }
    }

    static void iniciartablero()
    {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                tablero[i, j] = ' ';
    }
    static void mostrart()
    {
        Console.Clear();
        for (int i = 0; i < 3; i++)
        {
            Console.WriteLine(" " + tablero[i, 0] + " | " + tablero[i, 1] + " | " + tablero[i, 2]);
            if (i < 2)
                Console.WriteLine("---|---|---");
        }
    }

    static bool ganador()
    {
        for (int i = 0; i < 3; i++)
        {
            if (tablero[i, 0] == jugador && tablero[i, 1] == jugador && tablero[i, 2] == jugador)
                return true;
            if (tablero[0, i] == jugador && tablero[1, i] == jugador && tablero[2, i] == jugador)
                return true;
        }
        if (tablero[0, 0] == jugador && tablero[1, 1] == jugador && tablero[2, 2] == jugador)
            return true;
        if (tablero[0, 2] == jugador && tablero[1, 1] == jugador && tablero[2, 0] == jugador)
            return true;
        return false;
    }
}