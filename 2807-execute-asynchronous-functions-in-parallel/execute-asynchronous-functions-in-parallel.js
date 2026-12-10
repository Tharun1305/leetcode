var promiseAll = function(functions) {
    return new Promise((resolve, reject) => {
        if (functions.length === 0) {
            resolve([]);
            return;
        }
        const results = new Array(functions.length);
        let resolvedCount = 0;
        functions.forEach((fn, idx) => {
            fn().then(
                val => {
                    results[idx] = val;
                    resolvedCount++;
                    if (resolvedCount === functions.length) {
                        resolve(results);
                    }
                },
                err => reject(err)
            );
        });
    });
};
