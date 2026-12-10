function memoize(fn) {
    const root = new Map();
    const VAL = Symbol();
    return function(...args) {
        let curr = root;
        for (const arg of args) {
            if (!curr.has(arg)) curr.set(arg, new Map());
            curr = curr.get(arg);
        }
        if (curr.has(VAL)) return curr.get(VAL);
        const res = fn.apply(this, args);
        curr.set(VAL, res);
        return res;
    };
}