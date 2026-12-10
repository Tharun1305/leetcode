var cancellable = function(generator) {
    let cancelFn;
    const cancelPromise = new Promise((_, reject) => {
        cancelFn = () => reject("Cancelled");
    });
    cancelPromise.catch(() => {});

    const promise = (async () => {
        let next = generator.next();
        while (!next.done) {
            try {
                next = generator.next(await Promise.race([next.value, cancelPromise]));
            } catch (e) {
                next = generator.throw(e);
            }
        }
        return next.value;
    })();

    return [cancelFn, promise];
};