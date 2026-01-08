package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.util.AbstractSet;
import java.util.Set;

/* access modifiers changed from: package-private */
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public abstract class AbstractBaseGraph<N> implements BaseGraph<N> {
    /* access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$nodeInvalidatableSet$0(Object obj) {
        return Boolean.valueOf(nodes().contains(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$nodeInvalidatableSet$1(Object obj) {
        return String.format("Node %s that was used to generate this set is no longer in the graph.", obj);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$nodePairInvalidatableSet$2(Object obj, Object obj2) {
        boolean z;
        if (!nodes().contains(obj) || !nodes().contains(obj2)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$nodePairInvalidatableSet$3(Object obj, Object obj2) {
        return String.format("Node %s or node %s that were used to generate this set are no longer in the graph.", obj, obj2);
    }

    @Override // com.google.common.graph.BaseGraph
    public int degree(N n) {
        int i;
        if (isDirected()) {
            return IntMath.saturatedAdd(predecessors((AbstractBaseGraph<N>) n).size(), successors((AbstractBaseGraph<N>) n).size());
        }
        Set<N> adjacentNodes = adjacentNodes(n);
        if (!allowsSelfLoops() || !adjacentNodes.contains(n)) {
            i = 0;
        } else {
            i = 1;
        }
        return IntMath.saturatedAdd(adjacentNodes.size(), i);
    }

    public long edgeCount() {
        boolean z;
        long j = 0;
        for (N n : nodes()) {
            j += (long) degree(n);
        }
        if ((1 & j) == 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        return j >>> 1;
    }

    @Override // com.google.common.graph.BaseGraph
    public Set<EndpointPair<N>> edges() {
        return new AbstractSet<EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.1
            /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: com.google.common.graph.AbstractBaseGraph */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof EndpointPair)) {
                    return false;
                }
                EndpointPair<?> endpointPair = (EndpointPair) obj;
                if (!AbstractBaseGraph.this.isOrderingCompatible(endpointPair) || !AbstractBaseGraph.this.nodes().contains(endpointPair.nodeU()) || !AbstractBaseGraph.this.successors((AbstractBaseGraph) endpointPair.nodeU()).contains(endpointPair.nodeV())) {
                    return false;
                }
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return Ints.saturatedCast(AbstractBaseGraph.this.edgeCount());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set, java.lang.Iterable
            public UnmodifiableIterator<EndpointPair<N>> iterator() {
                return EndpointPairIterator.of(AbstractBaseGraph.this);
            }
        };
    }

    @Override // com.google.common.graph.BaseGraph
    public boolean hasEdgeConnecting(N n, N n2) {
        Preconditions.checkNotNull(n);
        Preconditions.checkNotNull(n2);
        return nodes().contains(n) && successors((AbstractBaseGraph<N>) n).contains(n2);
    }

    @Override // com.google.common.graph.BaseGraph
    public int inDegree(N n) {
        if (isDirected()) {
            return predecessors((AbstractBaseGraph<N>) n).size();
        }
        return degree(n);
    }

    @Override // com.google.common.graph.BaseGraph
    public ElementOrder<N> incidentEdgeOrder() {
        return ElementOrder.unordered();
    }

    @Override // com.google.common.graph.BaseGraph
    public Set<EndpointPair<N>> incidentEdges(N n) {
        Preconditions.checkNotNull(n);
        Preconditions.checkArgument(nodes().contains(n), "Node %s is not an element of this graph.", n);
        return (Set<EndpointPair<N>>) nodeInvalidatableSet(new IncidentEdgeSet<N>(this, n) { // from class: com.google.common.graph.AbstractBaseGraph.2
            /* access modifiers changed from: private */
            public /* synthetic */ EndpointPair lambda$iterator$0(Object obj) {
                return EndpointPair.ordered(obj, this.node);
            }

            /* access modifiers changed from: private */
            public /* synthetic */ EndpointPair lambda$iterator$1(Object obj) {
                return EndpointPair.ordered(this.node, obj);
            }

            /* access modifiers changed from: private */
            public /* synthetic */ EndpointPair lambda$iterator$2(Object obj) {
                return EndpointPair.unordered(this.node, obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set, java.lang.Iterable
            public UnmodifiableIterator<EndpointPair<N>> iterator() {
                if (this.graph.isDirected()) {
                    return Iterators.unmodifiableIterator(Iterators.concat(Iterators.transform(this.graph.predecessors((BaseGraph<N>) this.node).iterator(), new e(this)), Iterators.transform(Sets.difference(this.graph.successors((BaseGraph<N>) this.node), ImmutableSet.of(this.node)).iterator(), new f(this))));
                }
                return Iterators.unmodifiableIterator(Iterators.transform(this.graph.adjacentNodes(this.node).iterator(), new g(this)));
            }
        }, n);
    }

    public final boolean isOrderingCompatible(EndpointPair<?> endpointPair) {
        if (endpointPair.isOrdered() == isDirected()) {
            return true;
        }
        return false;
    }

    public final <T> Set<T> nodeInvalidatableSet(Set<T> set, N n) {
        return InvalidatableSet.of((Set) set, (Supplier<Boolean>) new Supplier(n) { // from class: com.google.common.graph.a
            public final /* synthetic */ Object b;

            {
                this.b = r2;
            }

            @Override // com.google.common.base.Supplier
            public final Object get() {
                return AbstractBaseGraph.this.lambda$nodeInvalidatableSet$0(this.b);
            }
        }, (Supplier<String>) new Supplier(n) { // from class: com.google.common.graph.b

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Object f1451a;

            {
                this.f1451a = r1;
            }

            @Override // com.google.common.base.Supplier
            public final Object get() {
                return AbstractBaseGraph.lambda$nodeInvalidatableSet$1(this.f1451a);
            }
        });
    }

    public final <T> Set<T> nodePairInvalidatableSet(Set<T> set, N n, N n2) {
        return InvalidatableSet.of((Set) set, (Supplier<Boolean>) new Supplier(n, n2) { // from class: com.google.common.graph.c
            public final /* synthetic */ Object b;
            public final /* synthetic */ Object c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // com.google.common.base.Supplier
            public final Object get() {
                return AbstractBaseGraph.this.lambda$nodePairInvalidatableSet$2(this.b, this.c);
            }
        }, (Supplier<String>) new Supplier(n, n2) { // from class: com.google.common.graph.d

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Object f1453a;
            public final /* synthetic */ Object b;

            {
                this.f1453a = r1;
                this.b = r2;
            }

            @Override // com.google.common.base.Supplier
            public final Object get() {
                return AbstractBaseGraph.lambda$nodePairInvalidatableSet$3(this.f1453a, this.b);
            }
        });
    }

    @Override // com.google.common.graph.BaseGraph
    public int outDegree(N n) {
        if (isDirected()) {
            return successors((AbstractBaseGraph<N>) n).size();
        }
        return degree(n);
    }

    public final void validateEndpoints(EndpointPair<?> endpointPair) {
        Preconditions.checkNotNull(endpointPair);
        Preconditions.checkArgument(isOrderingCompatible(endpointPair), "Mismatch: endpoints' ordering is not compatible with directionality of the graph");
    }

    @Override // com.google.common.graph.BaseGraph
    public boolean hasEdgeConnecting(EndpointPair<N> endpointPair) {
        Preconditions.checkNotNull(endpointPair);
        if (!isOrderingCompatible(endpointPair)) {
            return false;
        }
        N nodeU = endpointPair.nodeU();
        N nodeV = endpointPair.nodeV();
        if (!nodes().contains(nodeU) || !successors((AbstractBaseGraph<N>) nodeU).contains(nodeV)) {
            return false;
        }
        return true;
    }
}
