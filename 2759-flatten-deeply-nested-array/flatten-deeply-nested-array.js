var flat = function(arr, n) {
    const res = [];
    const dfs = (items, depth) => {
        for (const item of items) {
            if (Array.isArray(item) && depth < n) {
                dfs(item, depth + 1);
            } else {
                res.push(item);
            }
        }
    };
    dfs(arr, 0);
    return res;
};