const router = require('express').Router();
const userController = require('../controllers/userController');
const authMiddleware = require('../middlewares/authMiddleware');

router.get('/:id', authMiddleware, userController.getUser);
router.put('/:id/photo', authMiddleware, userController.updatePhoto);

module.exports = router;
