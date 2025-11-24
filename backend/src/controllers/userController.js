const User = require('../models/user');

exports.getUser = async (req, res) => {
  try {
    const userId = req.params.id;
    const user = await User.findById(userId).select('-password');
    if (!user) return res.status(404).json({ msg: 'Usuario no encontrado' });
    res.json(user);
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
};

exports.updatePhoto = async (req, res) => {
  try {
    const userId = req.params.id;
    const { photo } = req.body; // base64 string
    const user = await User.findByIdAndUpdate(userId, { photo }, { new: true }).select('-password');
    if (!user) return res.status(404).json({ msg: 'Usuario no encontrado' });
    res.json(user);
  } catch (err) {
    res.status(500).json({ error: err.message });
  }
};
