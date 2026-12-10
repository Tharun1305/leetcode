function memoize(fn) {
    const cache = new Map();
    return function(...args) {
        const key = JSON.stringify(args);
        if (cache.has(key)) return cache.get(key);
        const val = fn.apply(this, args);
        cache.set(key, val);
        return val;
    };
}