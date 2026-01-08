package com.oplus.andes.photos.kit.search.data;

import java.io.Serializable;

/* loaded from: classes7.dex */
public class AhoCorasickDoubleArrayTrie<V extends Serializable> implements Serializable {
    protected int[] base;
    protected int[] check;
    protected int[] fail;
    protected int[] l;
    protected int[][] output;
    protected int size;
    protected V[] v;
}
