package implementations;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import utilities.*;

/**
 * A concrete Binary Search Tree (BST) implementation for use in CPRG 304
 * at SAIT.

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
 * @author Ryan Dezall, Bao Nguyen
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
	 * <p>
	 * The iterator copies every element of this tree into its own list when
	 * it is created. Adding or removing elements from this tree afterwards
	 * does not change what the iterator returns.
	 * </p>
	 *
	 * @return a new in-order {@link Iterator} over a snapshot of this tree's
	 *         elements; never {@code null}
	 */
	@Override
	public Iterator inorderIterator()
	{
		return new InorderIterator( root );
	}

	/**
	 * {@inheritDoc}
	 * <p>
	 * The iterator copies every element of this tree into its own list when
	 * it is created. Adding or removing elements from this tree afterwards
	 * does not change what the iterator returns.
	 * </p>
	 *
	 * @return a new pre-order {@link Iterator} over a snapshot of this tree's
	 *         elements; never {@code null}
	 */
	@Override
	public Iterator preorderIterator()
	{
		return new PreorderIterator( root );
	}

	/**
	 * {@inheritDoc}
	 * <p>
	 * The iterator copies every element of this tree into its own list when
	 * it is created. Adding or removing elements from this tree afterwards
	 * does not change what the iterator returns.
	 * </p>
	 *
	 * @return a new post-order {@link Iterator} over a snapshot of this tree's
	 *         elements; never {@code null}
	 */
	@Override
	public Iterator postorderIterator()
	{
		return new PostorderIterator( root );
	}

	/**
	 * Base class for the three BST iterators.
	 * <p>
	 * Each iterator holds its own snapshot of the tree's elements, stored in
	 * traversal order. The subclass constructors fill this snapshot, so the
	 * copy is made when the iterator is created. The iterator then reads only
	 * from the snapshot and never from the original tree. Because
	 * {@link String} objects are immutable, copying them into a new list is a
	 * full deep copy: later calls to {@code add()}, {@code removeMin()},
	 * {@code removeMax()} or {@code clear()} on the tree do not affect an
	 * active iterator.
	 * </p>
	 */
	private static abstract class BSTreeIterator implements Iterator
	{
		/** Snapshot of the tree's elements, in traversal order. */
		protected final ArrayList<String> elements = new ArrayList<>();

		/** Index of the next element in {@link #elements} to return. */
		private int position = 0;

		/**
		 * Returns {@code true} if the snapshot has at least one more element
		 * to return.
		 *
		 * @return {@code true} if more elements remain; {@code false} otherwise
		 */
		@Override
		public boolean hasNext()
		{
			return position < elements.size();
		}

		/**
		 * Returns the next element from the snapshot and moves forward by one.
		 *
		 * @return the next {@link String} element in traversal order
		 * @throws NoSuchElementException if no elements remain
		 */
		@Override
		public String next() throws NoSuchElementException
		{
			if ( !hasNext() )
			{
				throw new NoSuchElementException( "No more elements in the iteration." );
			}
			return elements.get( position++ );
		}
	}

	/**
	 * Iterator that returns the tree's elements in in-order sequence
	 * (left, root, right), which is ascending lexicographic order.
	 */
	private static class InorderIterator extends BSTreeIterator
	{
		/**
		 * Creates an in-order iterator by copying the tree's elements into
		 * this iterator's snapshot.
		 */
		InorderIterator( BSTreeNode root )
		{
			copyInorder( root );
		}

		/**
		 * Recursively adds the elements of the subtree rooted at {@code node}
		 * to the snapshot in in-order sequence (left, root, right).
		 */
		private void copyInorder( BSTreeNode node )
		{
			if ( node == null )
			{
				return;
			}
			copyInorder( node.getLeft() );
			elements.add( node.getElement() );
			copyInorder( node.getRight() );
		}
	}

	/**
	 * Iterator that returns the tree's elements in pre-order sequence
	 * (root, left, right).
	 */
	private static class PreorderIterator extends BSTreeIterator
	{
		/**
		 * Creates a pre-order iterator by copying the tree's elements into
		 * this iterator's snapshot.
		 */
		PreorderIterator( BSTreeNode root )
		{
			copyPreorder( root );
		}

		/**
		 * Recursively adds the elements of the subtree rooted at {@code node}
		 * to the snapshot in pre-order sequence (root, left, right).
		 */
		private void copyPreorder( BSTreeNode node )
		{
			if ( node == null )
			{
				return;
			}
			elements.add( node.getElement() );
			copyPreorder( node.getLeft() );
			copyPreorder( node.getRight() );
		}
	}

	/**
	 * Iterator that returns the tree's elements in post-order sequence
	 * (left, right, root).
	 */
	private static class PostorderIterator extends BSTreeIterator
	{
		/**
		 * Creates a post-order iterator by copying the tree's elements into
		 * this iterator's snapshot.
		 *
		 */
		PostorderIterator( BSTreeNode root )
		{
			copyPostorder( root );
		}

		/**
		 * Recursively adds the elements of the subtree rooted at {@code node}
		 * to the snapshot in post-order sequence (left, right, root).
		 *
		 */
		private void copyPostorder( BSTreeNode node )
		{
			if ( node == null )
			{
				return;
			}
			copyPostorder( node.getLeft() );
			copyPostorder( node.getRight() );
			elements.add( node.getElement() );
		}
	}
}