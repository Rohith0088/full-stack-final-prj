import React from 'react';
import { useNavigate } from 'react-router-dom';

const Landing: React.FC = () => {
  const navigate = useNavigate();

  return (
    <section className="landing-page">
      <div className="landing-bg-orb orb-one" aria-hidden="true" />
      <div className="landing-bg-orb orb-two" aria-hidden="true" />
      <div className="landing-bg-orb orb-three" aria-hidden="true" />

      <div className="landing-shell">
        <p className="landing-kicker">Farm to Doorstep</p>
        <h1 className="landing-title">Liquid Fresh. Transparent Trust.</h1>
        <p className="landing-subtitle">
          Discover produce directly from nearby farmers with live availability,
          verified profiles, and seamless delivery.
        </p>

        <div className="landing-actions">
          <button className="landing-btn primary" onClick={() => navigate('/home')}>
            Enter Marketplace
          </button>
          <button className="landing-btn ghost" onClick={() => navigate('/signup')}>
            Create Account
          </button>
        </div>

        <div className="landing-stats">
          <div className="landing-stat-card">
            <strong>1.2K+</strong>
            <span>Farmers Onboarded</span>
          </div>
          <div className="landing-stat-card">
            <strong>24 hrs</strong>
            <span>Average Delivery</span>
          </div>
          <div className="landing-stat-card">
            <strong>98%</strong>
            <span>Freshness Rating</span>
          </div>
        </div>
      </div>
    </section>
  );
};

export default Landing;