.PHONY: help venv install run dev clean test lint format fix-install check-env update install-dev

# Variables
PYTHON := python3
VENV := venv
BIN := $(VENV)/bin
PYTHON_VENV := $(BIN)/python
PIP := $(BIN)/pip
UVICORN := $(BIN)/uvicorn
PORT := 8000
HOST := 0.0.0.0

# Colors for output
CYAN := \033[0;36m
GREEN := \033[0;32m
YELLOW := \033[0;33m
NC := \033[0m # No Color

help: ## Show this help message
	@echo "$(CYAN)People API - Python Backend Makefile$(NC)"
	@echo ""
	@echo "$(GREEN)Available targets:$(NC)"
	@grep -E '^[a-zA-Z_-]+:.*?## .*$$' $(MAKEFILE_LIST) | sort | awk 'BEGIN {FS = ":.*?## "}; {printf "  $(YELLOW)%-15s$(NC) %s\n", $$1, $$2}'

venv: ## Create virtual environment if it doesn't exist
	@if [ ! -d "$(VENV)" ]; then \
		echo "$(CYAN)Creating virtual environment...$(NC)"; \
		$(PYTHON) -m venv $(VENV); \
		echo "$(GREEN)Virtual environment created!$(NC)"; \
	else \
		echo "$(YELLOW)Virtual environment already exists$(NC)"; \
	fi

install: venv ## Install dependencies
	@echo "$(CYAN)Installing dependencies...$(NC)"
	$(PIP) install --upgrade pip setuptools wheel
	@echo "$(CYAN)Installing dependencies (allowing pip to find compatible versions)...$(NC)"
	@if ! $(PIP) install --only-binary :all: -r requirements.txt 2>/dev/null; then \
		echo "$(YELLOW)Some packages need to be built from source, installing with binary preference...$(NC)"; \
		$(PIP) install --prefer-binary -r requirements.txt || \
		$(PIP) install -r requirements.txt; \
	fi
	@echo "$(CYAN)Verifying installation...$(NC)"
	@$(PYTHON_VENV) -c "import uvicorn, fastapi, click, pydantic" && echo "$(GREEN)Core dependencies verified!$(NC)" || \
		(echo "$(YELLOW)Warning: Some dependencies may be missing. Run 'make fix-install' to fix.$(NC)"; exit 1)
	@echo "$(GREEN)Dependencies installed successfully!$(NC)"

fix-install: venv ## Fix incomplete installation by reinstalling all dependencies
	@echo "$(CYAN)Fixing installation...$(NC)"
	$(PIP) install --upgrade pip setuptools wheel
	@echo "$(CYAN)Installing with binary wheels preferred (to avoid Rust compilation)...$(NC)"
	@$(PIP) install --upgrade --prefer-binary -r requirements.txt || \
		(echo "$(YELLOW)Installation with binary wheels failed. Trying with source builds...$(NC)"; \
		 echo "$(YELLOW)Note: This may require Rust compiler for pydantic-core.$(NC)"; \
		 echo "$(CYAN)Install Rust: curl --proto '=https' --tlsv1.2 -sSf https://sh.rustup.rs | sh$(NC)"; \
		 $(PIP) install --upgrade -r requirements.txt)
	@echo "$(CYAN)Verifying installation...$(NC)"
	@$(PYTHON_VENV) -c "import uvicorn, fastapi, click, pydantic" && echo "$(GREEN)Installation verified!$(NC)" || \
		(echo "$(YELLOW)Installation incomplete. Please check errors above.$(NC)"; exit 1)
	@echo "$(GREEN)Installation fixed!$(NC)"

run: venv ## Run the application (production mode)
	@echo "$(CYAN)Starting FastAPI application on http://$(HOST):$(PORT)$(NC)"
	@echo "$(GREEN)Swagger UI: http://localhost:$(PORT)/docs$(NC)"
	$(UVICORN) main:app --host $(HOST) --port $(PORT)

dev: venv ## Run the application in development mode (with auto-reload)
	@echo "$(CYAN)Starting FastAPI application in development mode...$(NC)"
	@echo "$(GREEN)Swagger UI: http://localhost:$(PORT)/docs$(NC)"
	@echo "$(GREEN)ReDoc: http://localhost:$(PORT)/redoc$(NC)"
	$(UVICORN) main:app --reload --host $(HOST) --port $(PORT)

clean: ## Remove virtual environment and cache files
	@echo "$(CYAN)Cleaning up...$(NC)"
	rm -rf $(VENV)
	find . -type d -name __pycache__ -exec rm -r {} + 2>/dev/null || true
	find . -type f -name "*.pyc" -delete
	find . -type f -name "*.pyo" -delete
	find . -type f -name ".DS_Store" -delete
	@echo "$(GREEN)Cleanup complete!$(NC)"

test: venv ## Run tests (placeholder - add your test framework here)
	@echo "$(CYAN)Running tests...$(NC)"
	@echo "$(YELLOW)No tests configured yet$(NC)"

lint: venv ## Lint code with flake8 (if installed)
	@if $(PIP) show flake8 > /dev/null 2>&1; then \
		echo "$(CYAN)Linting code...$(NC)"; \
		$(BIN)/flake8 --exclude=$(VENV) . || true; \
	else \
		echo "$(YELLOW)flake8 not installed. Install with: make install-dev$(NC)"; \
	fi

format: venv ## Format code with black (if installed)
	@if $(PIP) show black > /dev/null 2>&1; then \
		echo "$(CYAN)Formatting code...$(NC)"; \
		$(BIN)/black . || true; \
	else \
		echo "$(YELLOW)black not installed. Install with: make install-dev$(NC)"; \
	fi

check-env: ## Check if virtual environment is activated
	@if [ -z "$$VIRTUAL_ENV" ]; then \
		echo "$(YELLOW)Warning: Virtual environment is not activated$(NC)"; \
		echo "$(CYAN)Activate it with: source $(VENV)/bin/activate$(NC)"; \
	else \
		echo "$(GREEN)Virtual environment is active: $$VIRTUAL_ENV$(NC)"; \
	fi

update: venv ## Update dependencies
	@echo "$(CYAN)Updating dependencies...$(NC)"
	$(PIP) install --upgrade pip
	$(PIP) install --upgrade -r requirements.txt
	@echo "$(GREEN)Dependencies updated!$(NC)"

install-dev: install ## Install development dependencies
	@echo "$(CYAN)Installing development dependencies...$(NC)"
	$(PIP) install black flake8 pytest pytest-cov || true
	@echo "$(GREEN)Development dependencies installed!$(NC)"

