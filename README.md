Building webhookapp came with various problems, including ensuring that every incoming webhook was processed correctly without duplication or data loss.
Maintaining idempotency and preventing repeated execution of the same event required a strong validation and hashing method.
Handling high-traffic or unreliable network situations drove me to design asynchronous queue-based processing so big tasks never block the main thread.
Another key hurdle was addressing bugs in the GitHub Release pipeline, where the wrong JAR artifact was getting connected initially.
I overcame issue by reorganizing the build pipeline and personally checking each release to ensure the correct JAR was published.
