import java.util.Arrays;

public class Board
{
	public static final int PLAYER_NONE = 0;
	public static final int PLAYER_1 = 1;
	public static final int PLAYER_2 = 2;
	public int[][] boardGrid;
	private WeightedQuickUnionUFCloneable unionizer;
	private int rows;
	private int columns;

	// Constructs a new board with the specified number of rows and columns
	public Board(int rows, int columns)
	{
		this.rows = rows;
		this.columns = columns;
		
		unionizer = new WeightedQuickUnionUFCloneable(rows * columns + 4);
				
		boardGrid = new int[rows][columns];
		
		for(int row = 0; row < rows; row ++)
		{
			for(int column = 0; column < columns; column ++)
			{
				boardGrid[row][column] = 0;
			}
		}
	}

	// Constructs a new Board that clones the state of the specified Board
	public Board(Board original)
	{		
		rows = original.getRows();
		columns = original.getRows();
		 
		unionizer = new WeightedQuickUnionUFCloneable(original.unionCopy());
		
		
		//boardGrid = original.board();
			
		boardGrid = new int[rows][columns];
		
		for(int row = 0; row < rows; row ++)
		{
			for(int column = 0; column < columns; column ++)
			{
				boardGrid[row][column] = original.board(row, column);
			}
		}
		
		
	}

	// Returns the total number of rows in this Board
	public int getRows()
	{
		return rows;
	}

	// Returns the total number of columns in this Board
	public int getColumns()
	{
		return columns;
	}

	// Returns one of the three "player" ints defined on this class
	// representing which player, if any, occupies the specified
	// location on the board
	public int getPlayer(Location location)
	{
		return boardGrid[location.getRow()][location.getColumn()];
	}

	// Places a game piece from the specified player (represented by
	// one of the three "player" ints defined on this class) into the
	// specified location on the board
	public void setPlayer(Location location, int player)
	{		
		boardGrid[location.getRow()][location.getColumn()] = player;
		
		if(location.getRow() != 0 && player == boardGrid[location.getRow() - 1][location.getColumn()])
		{
			unionizer.union(convertLoc(location), convertLoc(location) - columns);
		}
		
		if(location.getColumn() != columns - 1 && location.getRow() != 0 && player == boardGrid[location.getRow() - 1][location.getColumn() + 1])
		{
			unionizer.union(convertLoc(location), convertLoc(location) - columns + 1);
		}
		
		if(location.getColumn() != 0 && player == boardGrid[location.getRow()][location.getColumn() - 1])
		{
			unionizer.union(convertLoc(location), convertLoc(location) - 1);
		}
		
		if(location.getColumn() != columns - 1 && player == boardGrid[location.getRow()][location.getColumn() + 1])
		{
			unionizer.union(convertLoc(location), convertLoc(location) + 1);
		}
		
		if(location.getColumn() != 0 && location.getRow() != rows - 1 && player == boardGrid[location.getRow() + 1][location.getColumn() - 1])
		{
			unionizer.union(convertLoc(location), convertLoc(location) + columns - 1);
		}
		
		if(location.getRow() != rows - 1 && player == boardGrid[location.getRow() + 1][location.getColumn()])
		{
			unionizer.union(convertLoc(location), convertLoc(location) + columns);
		}
		
	
		
		if(location.getColumn() == 0 && player == 2)
		{
			unionizer.union(rows * columns + 3, convertLoc(location));
		}
		
		if(location.getColumn() == columns - 1 && player == 2)
		{
			unionizer.union(rows * columns + 1, convertLoc(location));
		}
		
		if(location.getRow() == 0 && player == 1)
		{
			unionizer.union(rows * columns, convertLoc(location));
		}
		
		if(location.getRow() == rows - 1 && player == 1)
		{
			unionizer.union(rows * columns + 2, convertLoc(location));
		}
		
		
	}

	// Although the GameManager does not need to call this method, the
	// tests will call it to help verify that you're using the
	// union-find data structure correctly
	public boolean isConnected(Location location1, Location location2)
	{
		return unionizer.connected(convertLoc(location1), convertLoc(location2));
	}

	// Returns whether the specified location on the board contains
	// a game piece that is connected to one of the corresponding
	// player's sides.
	public int getSideConnection(Location location)
	{
		if(boardGrid[location.getRow()][location.getColumn()] == 1 && unionizer.connected(rows * columns, convertLoc(location)) || unionizer.connected(rows * columns + 2, convertLoc(location)))
		{
			return PLAYER_1;
		}
		
		if(boardGrid[location.getRow()][location.getColumn()] == 2 && unionizer.connected(rows * columns + 1, convertLoc(location)) || unionizer.connected(rows * columns + 3, convertLoc(location)))
		{
			return PLAYER_2;
		}
		
		return PLAYER_NONE;
	}

	// Returns one of the three "player" ints indicating who is the winners
	// of the current Board.  PLAYER_NONE indicates no one has won yet.
	public int getCurrentWinner()
	{
		if(unionizer.connected(rows * columns, rows * columns + 2))
		{
			return PLAYER_1;
		}
		
		if(unionizer.connected(rows * columns + 1, rows * columns + 3))
		{
			return PLAYER_2;
		}
		
		return PLAYER_NONE;
	}
	
	public int convertLoc(Location loc)
	{
		return loc.getRow() * columns + loc.getColumn();
	}
	
	public int board(int r, int c)
	{
		return boardGrid[r][c];
	}
	
	public WeightedQuickUnionUFCloneable unionCopy()
	{
		return unionizer;
	}
}
