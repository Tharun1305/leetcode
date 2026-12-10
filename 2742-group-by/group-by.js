Array.prototype.groupBy = function(fn) {
    const res = {};
    for (let i = 0; i < this.length; i++) {
        const key = fn(this[i]);
        if (!(key in res)) res[key] = [];
        res[key].push(this[i]);
    }
    return res;
};