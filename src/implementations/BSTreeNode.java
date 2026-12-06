package implementations;

import java.io.Serializable;

/**
 * A single node in a Binary Search Tree (BST), used as the building block
 * for BST implementations in CPRG 304 at SAIT.
 * <p>
 * Each node stores a {@link String} element and maintains references to its
 * left and right child nodes. The left child holds a value that is
 * lexicographically less than this node's element, and the right child holds
 * a value that is lexicographically greater, consistent with BST ordering
 * via {@link String#compareTo(String)}.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code BSTreeNode<E extends Comparable<? super E>>}), allowing any
 * {@link Comparable} type to be stored in the node. Generic programming is
 * outside the scope of CPRG 304 and has therefore been omitted. All element
 * fields, parameters, and return types are fixed as {@link String} throughout
 * this class and its usages.
 * </p>
 *
 * @author Ryan Dezall
 */
public class BSTreeNode implements Serializable
{
	private static final long serialVersionUID = 1L;

	private String element;
	private BSTreeNode left;
	private BSTreeNode right;

	/**
	 * Constructs a new {@code BSTreeNode} with the specified {@link String}
	 * element and {@code null} left and right child references.
	 *
	 * @param element the {@link String} value to store in this node
	 */
	public BSTreeNode( String element )
	{
		this( element, null, null );
	}

	/**
	 * Constructs a new {@code BSTreeNode} with the specified {@link String}
	 * element and child node references.
	 *
	 * @param element the {@link String} value to store in this node
	 * @param left    the left child {@code BSTreeNode}, or {@code null}
	 * @param right   the right child {@code BSTreeNode}, or {@code null}
	 */
	public BSTreeNode( String element, BSTreeNode left, BSTreeNode right )
	{
		this.element = element;
		this.left = left;
		this.right = right;
	}

	/**
	 * Returns the {@link String} element stored in this node.
	 *
	 * @return the element stored in this node
	 */
	public String getElement()
	{
		return element;
	}

	/**
	 * Updates the {@link String} element stored in this node.
	 *
	 * @param element the new {@link String} element to store
	 */
	public void setElement( String element )
	{
		this.element = element;
	}

	/**
	 * Returns the left child of this node.
	 *
	 * @return the left child {@code BSTreeNode}, or {@code null} if none exists
	 */
	public BSTreeNode getLeft()
	{
		return left;
	}

	/**
	 * Sets the left child of this node.
	 *
	 * @param left the new left child {@code BSTreeNode}, or {@code null}
	 */
	public void setLeft( BSTreeNode left )
	{
		this.left = left;
	}

	/**
	 * Returns the right child of this node.
	 *
	 * @return the right child {@code BSTreeNode}, or {@code null} if none exists
	 */
	public BSTreeNode getRight()
	{
		return right;
	}

	/**
	 * Sets the right child of this node.
	 *
	 * @param right the new right child {@code BSTreeNode}, or {@code null}
	 */
	public void setRight( BSTreeNode right )
	{
		this.right = right;
	}
}
