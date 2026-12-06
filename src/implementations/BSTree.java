package implementations;

import java.io.Serializable;
import utilities.*;

/**
 * A concrete Binary Search Tree (BST) implementation for use in CPRG 304
 * at SAIT.
 * <p>
 * This class implements {@link BSTreeADT} and provides full functionality
 * for all standard BST operations, including insertion, search, removal of
 * minimum and maximum nodes, and three styles of tree traversal via
 * iterators. Elements are ordered using the natural lexicographic ordering
 * of {@link String} via {@link String#compareTo(String)}.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code BSTree<E extends Comparable<? super E>>}), allowing any
 * {@link Comparable} type to be stored in the tree. Generic programming is
 * outside the scope of CPRG 304 and has therefore been omitted. All element
 * fields, parameters, and return types are fixed as {@link String} throughout
 * this class and its implementations.
 * </p>
 *
 * @author Ryan Dezall
 */
public class BSTree implements BSTreeADT, Serializable
{
	private static final long serialVersionUID = 1L;

	private BSTreeNode root;
	private int size;

	/**
	 * Constructs an empty {@code BSTree}.
	 */
	public BSTree()
	{
		this.root = null;
		this.size = 0;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public BSTreeNode getRoot() throws NullPointerException
	{
		if ( root == null )
		{
			throw new NullPointerException( "Cannot get root of an empty tree." );
		}
		return root;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int getHeight()
	{
		return getHeightRecursive( root );
	}

	/**
	 * Recursively computes the height of the subtree rooted at {@code node}.
	 *
	 * @param node the root of the subtree
	 * @return the height of the subtree; {@code 0} if {@code node} is {@code null}
	 */
	private int getHeightRecursive( BSTreeNode node )
	{
		if ( node == null )
		{
			return 0;
		}
		int leftHeight = getHeightRecursive( node.getLeft() );
		int rightHeight = getHeightRecursive( node.getRight() );
		return 1 + Math.max( leftHeight, rightHeight );
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int size()
	{
		return size;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean isEmpty()
	{
		return size == 0;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void clear()
	{
		root = null;
		size = 0;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean contains( String entry ) throws NullPointerException
	{
		if ( entry == null )
		{
			throw new NullPointerException( "Cannot search for a null entry." );
		}
		return search( entry ) != null;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public BSTreeNode search( String entry ) throws NullPointerException
	{
		if ( entry == null )
		{
			throw new NullPointerException( "Cannot search for a null entry." );
		}

		BSTreeNode current = root;
		while ( current != null )
		{
			int cmp = entry.compareTo( current.getElement() );
			if ( cmp == 0 )
			{
				return current;
			}
			else if ( cmp < 0 )
			{
				current = current.getLeft();
			}
			else
			{
				current = current.getRight();
			}
		}
		return null;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean add( String newEntry ) throws NullPointerException
	{
		if ( newEntry == null )
		{
			throw new NullPointerException( "Cannot add a null entry to the tree." );
		}

		if ( root == null )
		{
			root = new BSTreeNode( newEntry );
			size++;
			return true;
		}

		BSTreeNode current = root;
		while ( true )
		{
			int cmp = newEntry.compareTo( current.getElement() );
			if ( cmp == 0 )
			{
				return false;
			}
			else if ( cmp < 0 )
			{
				if ( current.getLeft() == null )
				{
					current.setLeft( new BSTreeNode( newEntry ) );
					size++;
					return true;
				}
				current = current.getLeft();
			}
			else
			{
				if ( current.getRight() == null )
				{
					current.setRight( new BSTreeNode( newEntry ) );
					size++;
					return true;
				}
				current = current.getRight();
			}
		}
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public BSTreeNode findMin()
	{
		if ( root == null )
		{
			return null;
		}

		BSTreeNode current = root;
		while ( current.getLeft() != null )
		{
			current = current.getLeft();
		}
		return current;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public BSTreeNode findMax()
	{
		if ( root == null )
		{
			return null;
		}

		BSTreeNode current = root;
		while ( current.getRight() != null )
		{
			current = current.getRight();
		}
		return current;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public BSTreeNode removeMin()
	{
		if ( root == null )
		{
			return null;
		}

		if ( root.getLeft() == null )
		{
			BSTreeNode removed = root;
			root = root.getRight();
			removed.setRight( null );
			size--;
			return removed;
		}

		BSTreeNode parent = root;
		BSTreeNode current = root.getLeft();
		while ( current.getLeft() != null )
		{
			parent = current;
			current = current.getLeft();
		}

		parent.setLeft( current.getRight() );
		current.setRight( null );
		size--;
		return current;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public BSTreeNode removeMax()
	{
		if ( root == null )
		{
			return null;
		}

		if ( root.getRight() == null )
		{
			BSTreeNode removed = root;
			root = root.getLeft();
			removed.setLeft( null );
			size--;
			return removed;
		}

		BSTreeNode parent = root;
		BSTreeNode current = root.getRight();
		while ( current.getRight() != null )
		{
			parent = current;
			current = current.getRight();
		}

		parent.setRight( current.getLeft() );
		current.setLeft( null );
		size--;
		return current;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Iterator inorderIterator()
	{
		// TODO: Person 2 - implement in-order iterator
		throw new UnsupportedOperationException( "inorderIterator() not yet implemented." );
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Iterator preorderIterator()
	{
		// TODO: Person 2 - implement pre-order iterator
		throw new UnsupportedOperationException( "preorderIterator() not yet implemented." );
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Iterator postorderIterator()
	{
		// TODO: Person 2 - implement post-order iterator
		throw new UnsupportedOperationException( "postorderIterator() not yet implemented." );
	}
}
